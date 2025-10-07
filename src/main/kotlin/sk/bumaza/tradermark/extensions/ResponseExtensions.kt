package sk.bumaza.tradermark.extensions

import org.springframework.data.domain.Page
import sk.bumaza.tradermark.dto.*
import sk.bumaza.tradermark.entity.TradeMark


fun TradeMark.toApiResponse() = SuccessResponse(data = toDetailDTO())

fun APIError.toApiResponse() = ErrorResponse(listOf(this))

fun List<String>.toErrorResponse() = ErrorResponse(this)

fun<T> Page<T>.toPageResponse() = PageResponse(
        content.filter { it is TradeMark }.map { (it as TradeMark).toListDTO() },
        number, totalElements, totalPages)


fun TradeMark.toListDTO() = TradeMarkListDTO(name, markFeature, statusCode, appLanguage, expiryDate)

fun TradeMark.toDetailDTO() = TradeMarkDetailDTO(name, markFeature, statusCode, appLanguage, expiryDate, applicationNumber, description, secondLanguage, applicationDate, registrationDate)