package sk.bumaza.tradermark

import org.simpleframework.xml.Element
import org.simpleframework.xml.Root

@Root(name = "Transaction", strict = false)
class Transaction {

    @field:Element(name = "TradeMarkTransactionBody", required = true)
    lateinit var body: TradeMarkTransactionBody
}

@Root(name = "TradeMarkTransactionBody", strict = false)
class TradeMarkTransactionBody {

    @field:Element(name = "TransactionContentDetails", required = true)
    lateinit var details: TransactionContentDetails
}

@Root(name = "TransactionContentDetails", strict = false)
class TransactionContentDetails {

    @field:Element(name = "TransactionData", required = true)
    lateinit var data: TransactionData
}

@Root(name = "TransactionData", strict = false)
class TransactionData {
    @field:Element(name = "TradeMarkDetails", required = true)
    lateinit var details: TradeMarkDetails
}

@Root(name = "TradeMarkDetails", strict = false)
class TradeMarkDetails {
    @field:Element(name = "TradeMark", required = true)
    lateinit var tradeMark: TradeMark
}

@Root(name = "TradeMark", strict = false)
class TradeMark {
    @field:Element(name = "MarkFeature", required = true)
    var markFeature: String? = null

    @field:Element(name = "ApplicationNumber", required = true)
    var applicationNumber: String? = null

    @field:Element(name = "ApplicationDate", required = false)
    var applicationDate: String? = null

    @field:Element(name = "RegistrationDate", required = false)
    var registrationDate: String? = null

    @field:Element(name = "ExpiryDate", required = false)
    var expiryDate: String? = null

    @field:Element(name = "WordMarkSpecification", required = false)
    var specification: WordMarkSpecification? = null

    @field:Element(name = "MarkCurrentStatusCode", required = true)
    var statusCode: String? = null

    @field:Element(name = "ApplicationLanguageCode", required = false)
    var appLanguageCode: String? = null

    @field:Element(name = "SecondLanguageCode", required = false)
    var secondLanguageCode: String? = null
}


@Root(name = "WordMarkSpecification", strict = false)
class WordMarkSpecification {
    @field:Element(name = "MarkVerbalElementText", required = true)
    var text: String? = null
}


