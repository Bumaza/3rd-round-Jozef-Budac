package sk.bumaza.tradermark.utils

import org.springframework.data.domain.Page
import org.springframework.data.domain.Pageable
import org.springframework.stereotype.Component
import sk.bumaza.tradermark.entity.TradeMark
import sk.bumaza.tradermark.repository.TradeMarkRepository

interface SearchInterface{
    fun searchQuery(type: SearchType, search: String,
                    ignoreCase: Boolean, pageable: Pageable): Page<TradeMark>
}

@Component
class SearchFactory(
    private val repository: TradeMarkRepository
) : SearchInterface {

    override fun searchQuery(type: SearchType, search: String,
                             ignoreCase: Boolean, pageable: Pageable) =
        when(type) {

            SearchType.StartWith -> {
                when(ignoreCase) {
                    true    ->  repository.findByNameStartsWithIgnoreCase(search, pageable)
                    false   ->  repository.findByNameStartsWith(search, pageable)
                }
            }

            SearchType.Contains -> {
                when(ignoreCase) {
                    true    ->  repository.findByNameContainingIgnoreCase(search, pageable)
                    false   ->  repository.findByNameContaining(search, pageable)
                }
            }
        }
}