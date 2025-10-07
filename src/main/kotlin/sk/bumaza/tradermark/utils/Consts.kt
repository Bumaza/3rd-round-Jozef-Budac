package sk.bumaza.tradermark.utils

import org.springframework.data.domain.PageRequest
import java.text.SimpleDateFormat


object Parser {
    const val numberOfWorkers = 4
    val acceptedMarkFeatures = setOf("word")

}

object SQL {
    object Error {
        const val uniqueConstraintCode = 23505
    }
}

object API {
    const val defaultSearchType = "Contains"
    const val defaultIgnoreCase = "true"
    const val defaultPage = "0"
    const val defaultPageSize = "20"

    const val minimumSearchQueryLength = 1
    const val maximumPageSize = 100

    val defaultPageable = PageRequest.of(0, 20)
}

object DateUtils{
    val xmlFormatter = SimpleDateFormat("yyyy-MM-dd")
}