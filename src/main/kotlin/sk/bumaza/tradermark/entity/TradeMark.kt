package sk.bumaza.tradermark.entity

import org.hibernate.annotations.CreationTimestamp
import org.hibernate.annotations.UpdateTimestamp
import java.time.Instant
import java.util.*
import javax.persistence.*

@Entity
@Table(name = "trademarks", indexes = [
    Index(name = "name_idx", columnList = "name")
])
data class TradeMark(

    @Column(unique = true)
    var applicationNumber: String? = null,
    @Column(unique = true)
    var name: String? = null,

    var description: String? = null,
    var markFeature: String? = null,

    var statusCode: String? = null,
    var appLanguage: String? = null,
    var secondLanguage: String? = null,

    var applicationDate: Date? = null,
    var registrationDate: Date? = null,
    var expiryDate: Date? = null,

) : BaseEntity()