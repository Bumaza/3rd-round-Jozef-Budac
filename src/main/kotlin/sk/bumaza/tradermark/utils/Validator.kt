package sk.bumaza.tradermark.utils

object Validator {

    fun validateSearchParams(search: String, searchType: String,  pageNumber: Int, pageSize: Int) : List<String>{

        val errors = mutableListOf<String>()

        if(search.isEmpty()) {
            errors.add("Searched text must be not empty.")
        }

        if(search.length < API.minimumSearchQueryLength) {
            errors.add("Searched text has to be at least of length ${API.minimumSearchQueryLength}.")
        }

        if(pageNumber < 0) {
            errors.add("Page number must be greater or equal to 0.")
        }

        if(pageSize <= 0) {
            errors.add("Page number must be greater than 0.")
        }

        if(pageSize >= API.maximumPageSize) {
            errors.add("Page number must be less or equal than ${API.maximumPageSize}")
        }

        try {
            SearchType.valueOf(searchType)
        } catch (e: IllegalArgumentException) {
            errors.add("Invalid search type parameter. " +
                    "Valid options are: ${SearchType.values().map { it.toString() }}")
        }

        return errors
    }
}