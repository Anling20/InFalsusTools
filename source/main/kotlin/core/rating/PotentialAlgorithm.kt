package cn.anling.inftool.core.rating

import cn.anling.inftool.core.model.DiveRecord
import cn.anling.inftool.core.model.ProcessedDiveRecord
import cn.anling.inftool.core.song.ConstantTable

sealed class PotentialAlgorithm(val id: String, val name: String) {
    abstract fun calcPlayPotential(
        histories: List<DiveRecord>,
        constantTable: ConstantTable,
        playRecord: DiveRecord,
    ): Double

    abstract fun calcPotential(
        histories: List<ProcessedDiveRecord>,
        constantTable: ConstantTable,
    ): Double

    abstract fun contents(
        histories: List<ProcessedDiveRecord>,
        constantTable: ConstantTable,
    ): Map<String, List<ProcessedDiveRecord>>

    companion object {
        val builtin by lazy {
            listOf(
                InFalsusToolsPotentialAlgorithm,
                InFalsusToolsR10PotentialAlgorithm,
                ArcaeaPotentialAlgorithm,
                ArcaeaClassicPotentialAlgorithm,
            )
        }
    }
}
