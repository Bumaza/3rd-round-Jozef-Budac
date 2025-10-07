package sk.bumaza.tradermark.dto

import lombok.Data
import java.io.Serializable
import java.util.*

open class ApiResponse(
    var success: Boolean
) : Serializable

data class APIError(val message: String, val code: String)

@Data
data class PageResponse<T>(
    val data: List<T>,
    val currentPage: Int,
    val totalItems: Long,
    val totalPages: Int
): ApiResponse(success = true)

data class SuccessResponse<T>(
    val data: T
) : ApiResponse(success = true)

data class ErrorResponse<T>(
    val errors: List<T>
) : ApiResponse(success = false)


open class TradeMarkListDTO(
    val name: String?,
    val markFeature: String?,
    val statusCode: String?,
    val appLanguage: String?,
    val expiryDate: Date?
)

class TradeMarkDetailDTO(
    name: String?,
    markFeature: String?,
    statusCode: String?,
    appLanguage: String?,
    expiryDate: Date?,

    val applicationNumber: String?,
    val description: String?,

    val secondLanguage: String?,

    val applicationDate: Date?,
    val registrationDate: Date?,

) : TradeMarkListDTO(name, markFeature, statusCode, appLanguage, expiryDate)