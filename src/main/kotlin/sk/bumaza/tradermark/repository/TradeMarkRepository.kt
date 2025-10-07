package sk.bumaza.tradermark.repository

import org.springframework.data.domain.Page
import org.springframework.data.domain.Pageable
import org.springframework.data.repository.PagingAndSortingRepository
import sk.bumaza.tradermark.entity.TradeMark
import java.util.*

interface TradeMarkRepository : PagingAndSortingRepository<TradeMark, Long> {

    fun findByApplicationNumber(applicationNumber: String): TradeMark?
    fun findByName(name: String): Optional<TradeMark>

    //searching queries

    fun findByNameContaining(name: String, pageable: Pageable) : Page<TradeMark>
    fun findByNameContainingIgnoreCase(name: String, pageable: Pageable) : Page<TradeMark>

    fun findByNameStartsWith(name: String, pageable: Pageable) : Page<TradeMark>
    fun findByNameStartsWithIgnoreCase(name: String, pageable: Pageable) : Page<TradeMark>

}