package sk.bumaza.tradermark

import org.junit.jupiter.api.*
import org.springframework.boot.test.context.SpringBootTest
import org.springframework.test.annotation.DirtiesContext
import org.springframework.test.context.ActiveProfiles
import sk.bumaza.tradermark.entity.TradeMark
import sk.bumaza.tradermark.repository.TradeMarkRepository
import sk.bumaza.tradermark.utils.SearchFactory
import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Assertions.assertThrows
import org.springframework.beans.factory.annotation.Autowired
import sk.bumaza.tradermark.controller.SearchController
import sk.bumaza.tradermark.dto.ErrorResponse
import sk.bumaza.tradermark.utils.API
import sk.bumaza.tradermark.utils.TradeMarkNotFoundException
import sk.bumaza.tradermark.utils.SearchType

@DirtiesContext(classMode = DirtiesContext.ClassMode.BEFORE_CLASS)
@TestInstance(TestInstance.Lifecycle.PER_CLASS)
@ActiveProfiles("test")
@SpringBootTest
class ApiTest {

    @Autowired
    lateinit var searchFactory: SearchFactory

    @Autowired
    lateinit var repository: TradeMarkRepository

    @Autowired
    lateinit var searchController: SearchController

    @BeforeEach
    fun setupDatabase(){
        MockData.tradeMarkList.forEach {
            repository.save(TradeMark(name = it))
        }
    }

    @AfterEach
    fun clearDatabase(){
        repository.deleteAll()
    }

    @Test
    fun testExactSearch(){
        val response = searchController.getTradeMark("apple")

        assertEquals("apple", response.body?.data?.name)
    }

    @Test
    fun testNotFoundException(){
        val exception = assertThrows(TradeMarkNotFoundException::class.java) {
            searchController.getTradeMark("applE")
        }

        assertEquals(exception.javaClass.simpleName, TradeMarkNotFoundException::class.simpleName)
    }

    @Test
    fun shouldReturnValidateError(){
        val response = searchController.getTradeMarks("",
            searchType = "searchtype",
            pageNumber = -1, pageSize = 0,
            ignoreCase = true)

        val err = response.body as ErrorResponse<*>
        assertEquals(5 , err.errors.size)
    }

    @Test
    fun testNameStartsWith() {

        val resultCount = searchFactory.searchQuery(SearchType.StartWith,
            "a", false, API.defaultPageable).totalElements

        assertEquals(2, resultCount)
    }

    @Test
    fun testNameStartsWithIgnoreCase() {

        val resultCount = searchFactory.searchQuery(SearchType.StartWith,
            "a", true, API.defaultPageable).totalElements

        assertEquals(4, resultCount)
    }

    @Test
    fun testNameContains() {

        val resultCount = searchFactory.searchQuery(SearchType.Contains,
            "be", false, API.defaultPageable).totalElements

        assertEquals(2, resultCount)
    }

    @Test
    fun testNameContainsIgnoreCase() {

        val resultCount = searchFactory.searchQuery(SearchType.Contains,
            "e", true, API.defaultPageable).totalElements

        assertEquals(6, resultCount)
    }

}