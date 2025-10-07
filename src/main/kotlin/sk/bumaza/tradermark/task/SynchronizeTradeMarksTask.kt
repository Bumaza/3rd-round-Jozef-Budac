package sk.bumaza.tradermark.task

import org.hibernate.engine.jdbc.spi.SqlExceptionHelper
import org.simpleframework.xml.core.Persister
import org.springframework.beans.factory.annotation.Autowired
import org.springframework.context.annotation.Bean
import org.springframework.core.io.ResourceLoader
import org.springframework.scheduling.annotation.Scheduled
import org.springframework.stereotype.Component
import sk.bumaza.tradermark.Transaction
import sk.bumaza.tradermark.extensions.markFeature
import sk.bumaza.tradermark.extensions.name
import sk.bumaza.tradermark.extensions.toEntity
import sk.bumaza.tradermark.extensions.tradeMark
import sk.bumaza.tradermark.repository.TradeMarkRepository
import sk.bumaza.tradermark.utils.Parser
import sk.bumaza.tradermark.utils.SQL
import java.io.File
import java.sql.SQLException
import kotlin.system.measureTimeMillis

@Component
class SynchronizeTradeMarksTask(
    private val repository: TradeMarkRepository,
    private val resourceLoader: ResourceLoader,
) {

    private val serializer = Persister()

    //@Scheduled
    fun loadData() {
        println("Synchronizing trademarks...")

        val resource = resourceLoader.getResource("classpath:data")
        val file = resource.file

        val allFiles = file.walkTopDown()
                            .filter { it.extension == "xml" }
                            .toMutableList()

        val sizeOfChunk : Int = allFiles.size / Parser.numberOfWorkers
        val chunks = allFiles.chunked(sizeOfChunk)

        val executionTime = measureTimeMillis {

            chunks.parallelStream().forEach { chunk ->
                parseXmlFiles(chunk)
            }
        }

        println("Time: $executionTime ms\nSynchronization process ended.")
    }


    fun parseXmlFiles(files: List<File>) {
        println("Thread: ${Thread.currentThread().name} Chunk size: ${files.size}")
        var crashed = 0

        files.forEach { file ->
            try {
                val transaction = serializer.read(Transaction::class.java, file)

                if(Parser.acceptedMarkFeatures.contains(transaction.markFeature.lowercase())){
                    try {
                        repository.save(transaction.tradeMark.toEntity())
                    } catch (exception: SQLException){
                        if(exception.errorCode == SQL.Error.uniqueConstraintCode) {
                            //TODO update?
                        }
                    }
                }
            } catch (exception: Exception){
                crashed++
                println("Failed to load: ${file}")
            }
        }

        println("Failted to load in total: $crashed files")
    }

}