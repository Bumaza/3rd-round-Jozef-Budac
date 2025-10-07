package sk.bumaza.tradermark.extensions

import sk.bumaza.tradermark.TradeMark
import sk.bumaza.tradermark.Transaction


val Transaction.tradeMark: TradeMark
    get() = body.details.data.details.tradeMark

val Transaction.markFeature: String
    get() = tradeMark.markFeature ?: ""

val TradeMark.name: String
    get() = specification?.text ?: ""
