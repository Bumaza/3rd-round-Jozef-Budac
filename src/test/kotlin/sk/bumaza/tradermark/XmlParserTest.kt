package sk.bumaza.tradermark

import org.junit.jupiter.api.Test
import org.simpleframework.xml.core.Persister
import org.junit.jupiter.api.Assertions.assertEquals
import org.springframework.beans.factory.annotation.Autowired
import org.springframework.boot.test.context.SpringBootTest
import org.springframework.core.io.ResourceLoader
import sk.bumaza.tradermark.extensions.tradeMark
import sk.bumaza.tradermark.repository.TradeMarkRepository
import sk.bumaza.tradermark.task.SynchronizeTradeMarksTask


@SpringBootTest
class XmlParserTest {

    @Autowired
    lateinit var parseTask: SynchronizeTradeMarksTask

    @Test
    fun testXMLParse() {
        val serializer = Persister()
        val transaction = serializer.read(Transaction::class.java, MockData.xml)

        assertEquals("word", transaction.tradeMark.markFeature?.lowercase())
    }

    @Test
    fun testLoadingData() {
        parseTask.loadData()
    }
}