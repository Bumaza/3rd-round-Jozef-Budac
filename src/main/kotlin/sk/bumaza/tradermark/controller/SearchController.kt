package sk.bumaza.tradermark.controller

import org.springframework.data.domain.PageRequest
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.*
import sk.bumaza.tradermark.extensions.toApiResponse
import sk.bumaza.tradermark.extensions.toErrorResponse
import sk.bumaza.tradermark.extensions.toPageResponse
import sk.bumaza.tradermark.repository.TradeMarkRepository
import sk.bumaza.tradermark.service.SearchService
import sk.bumaza.tradermark.utils.*

@RestController
@RequestMapping("/api/v1/search")
class SearchController(
    private val searchService: SearchService
) {

    @GetMapping
    fun getTradeMarks(
        @RequestParam(required = false) search: String,
        @RequestParam(defaultValue = API.defaultSearchType) searchType: String,
        @RequestParam(defaultValue = API.defaultIgnoreCase) ignoreCase: Boolean,
        @RequestParam(defaultValue = API.defaultPage) pageNumber: Int,
        @RequestParam(defaultValue = API.defaultPageSize) pageSize: Int
    ) : ResponseEntity<*> {

        val validationErrors = Validator.validateSearchParams(search, searchType, pageNumber, pageSize)

        if(validationErrors.isNotEmpty()) {
            return ResponseEntity.badRequest().body(validationErrors.toErrorResponse())
        }

        return ResponseEntity.ok(
            searchService.searchForTrademarks(searchType, search, ignoreCase, pageNumber, pageSize)
                .toPageResponse()
        )
    }


    @GetMapping("/{name}")
    fun getTradeMark(@PathVariable(value = "name") tradeMarkName: String) =
        searchService.findTrademarkByName(tradeMarkName)
            .map { tradeMark ->
                ResponseEntity.ok(tradeMark.toApiResponse())
            }.orElseThrow{
                TradeMarkNotFoundException("$tradeMarkName was not found in DB.")
            }

    @GetMapping("/types")
    fun getSearchTypes() = SearchType.values()
}