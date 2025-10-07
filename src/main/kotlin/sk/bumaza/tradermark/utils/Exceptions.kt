package sk.bumaza.tradermark.utils

import org.springframework.http.HttpStatus
import org.springframework.web.bind.annotation.ResponseStatus

@ResponseStatus(HttpStatus.NOT_FOUND)
class TradeMarkNotFoundException(message: String): Exception(message)