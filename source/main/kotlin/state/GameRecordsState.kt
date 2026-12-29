package cn.anling.inftool.state

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableDoubleStateOf
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.setValue
import cn.anling.inftool.core.model.ProcessedDiveRecord
import cn.anling.inftool.core.parser.HistoryParser
import cn.anling.inftool.core.rating.PotentialAlgorithm
import cn.anling.inftool.core.rating.process
import cn.anling.inftool.infrastructure.filesystem.readBytesWhenAvailable
import cn.anling.inftool.core.song.ConstantTable
import cn.anling.inftool.core.rating.toDiveRecord
import io.github.vinceglb.filekit.PlatformFile

class GameRecordsState {
    val historyRecords = mutableStateListOf<ProcessedDiveRecord>()
    var potential by mutableDoubleStateOf(0.0)

    suspend fun update(saveFile: PlatformFile, algorithm: PotentialAlgorithm, constantTable: ConstantTable) {
        val histories = HistoryParser.parse(saveFile.readBytesWhenAvailable())
        val diveRecords = histories.map { it.toDiveRecord() }
        historyRecords.clear()
        historyRecords.addAll(
            diveRecords.map { record ->
                record.process(
                    histories = diveRecords,
                    levelMap = constantTable,
                    algorithm = algorithm,
                )
            }
        )
        potential = algorithm.calcPotential(historyRecords, constantTable)
    }
}
