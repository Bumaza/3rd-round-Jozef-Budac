package sk.bumaza.tradermark.extensions

import sk.bumaza.tradermark.TradeMark
import sk.bumaza.tradermark.utils.DateUtils
import java.text.SimpleDateFormat


fun TradeMark.toEntity() = sk.bumaza.tradermark.entity.TradeMark(
    applicationNumber = applicationNumber,
    name = name,
    description = "",
    markFeature = markFeature,
    statusCode = statusCode,
    appLanguage = appLanguageCode,
    secondLanguage = secondLanguageCode,
    applicationDate = applicationDate?.toDate(),
    registrationDate = registrationDate?.toDate(),
    expiryDate = expiryDate?.toDate()
)

fun String.toDate() = DateUtils.xmlFormatter.parse(this)