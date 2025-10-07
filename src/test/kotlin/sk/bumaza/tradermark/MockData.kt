package sk.bumaza.tradermark

object MockData {

    val exampleXmlDate = "2002-09-05"

    val tradeMarkList = listOf("apple", "alphabet", "ALPHABET", "AppLE", "Meta", "Uber")

    val xml = """
       <?xml version="1.0" encoding="UTF-8"?>
       <Transaction xmlns="http://euipo.europa.eu/trademark/data" xmlns:xsi="http://www.w3.org/2001/XMLSchema-instance" xsi:schemaLocation="http://euipo.europa.eu/trademark/data http://euipo.europa.eu/schemas/trademark/EM-TM-TradeMark-V3-2.xsd">
       <TransactionHeader>
       		<SenderDetails>
       			<RequestProducerDateTime>2019-10-01T16:31:53</RequestProducerDateTime>
       		</SenderDetails>
       	</TransactionHeader>
       <TradeMarkTransactionBody>
       <TransactionContentDetails>
       <TransactionIdentifier>002026193</TransactionIdentifier>
       <TransactionCode>EM-Trade Mark</TransactionCode>
       <TransactionData>
       <TradeMarkDetails>
       <TradeMark operationCode="Insert">
       <RegistrationOfficeCode>EM</RegistrationOfficeCode>
       <ApplicationNumber>002026193</ApplicationNumber>
       <ApplicationDate>2001-01-04</ApplicationDate>
       <RegistrationDate>2002-07-10</RegistrationDate>
       <ApplicationLanguageCode>en</ApplicationLanguageCode>
       <SecondLanguageCode>fr</SecondLanguageCode>
       <ExpiryDate>2021-01-04</ExpiryDate>
       <MarkCurrentStatusCode milestone="23" status="1">Registered</MarkCurrentStatusCode>
       <MarkCurrentStatusDate>2002-09-05</MarkCurrentStatusDate>
       <KindMark>Individual</KindMark>
       <MarkFeature>Word</MarkFeature>
       <TradeDistinctivenessIndicator>false</TradeDistinctivenessIndicator>
       <WordMarkSpecification>
       <MarkVerbalElementText>NOMAD</MarkVerbalElementText>
       </WordMarkSpecification>
       </TradeMark>
       </TradeMarkDetails>
       </TransactionData>
       </TransactionContentDetails>
       </TradeMarkTransactionBody>
       </Transaction>
    """.trimIndent()
}