package sk.bumaza.tradermark.service

import org.springframework.data.domain.PageRequest
import org.springframework.stereotype.Service
import sk.bumaza.tradermark.repository.TradeMarkRepository
import sk.bumaza.tradermark.utils.SearchFactory
import sk.bumaza.tradermark.utils.SearchType

@Service
class SearchService(
    private val searchFactory: SearchFactory,
    private val repository: TradeMarkRepository,
) {

    fun searchForTrademarks(searchType: String, search: String,
                            ignoreCase: Boolean, pageNumber: Int, pageSize: Int) =
        searchFactory.searchQuery(SearchType.valueOf(searchType), search, ignoreCase, PageRequest.of(pageNumber, pageSize))

    fun findTrademarkByName(tradeMarkName: String) = repository.findByName(tradeMarkName)
}