package sk.bumaza.tradermark.utils

import org.springframework.http.HttpHeaders
import org.springframework.http.HttpStatus
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.ControllerAdvice
import org.springframework.web.bind.annotation.ExceptionHandler
import org.springframework.web.context.request.WebRequest
import sk.bumaza.tradermark.dto.APIError
import sk.bumaza.tradermark.extensions.toApiResponse

@ControllerAdvice
class ExceptionConfig {

    @ExceptionHandler(value = [TradeMarkNotFoundException::class])
    fun handleApiNotFoundException(ex: Exception, request: WebRequest)
        = handleException(ex.message, "001", HttpStatus.NOT_FOUND)

    fun handleException(message: String?, code: String?, status: HttpStatus)
        = ResponseEntity(
            APIError(message ?: "Unknown", code ?: "-1").toApiResponse(),
            HttpHeaders(),
            status)
}