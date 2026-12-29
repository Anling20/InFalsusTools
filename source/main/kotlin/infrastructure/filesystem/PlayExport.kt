package cn.anling.inftool.infrastructure.filesystem

import cn.anling.inftool.core.model.ClearType.DiveCleared
import cn.anling.inftool.core.model.ClearType.DiveFailed
import cn.anling.inftool.core.model.ClearType.FullLink
import cn.anling.inftool.core.model.ClearType.None
import cn.anling.inftool.core.model.ClearType.PerfectDive
import cn.anling.inftool.core.model.Difficult.EVO
import cn.anling.inftool.core.model.Difficult.FBD
import cn.anling.inftool.core.model.Difficult.MIN
import cn.anling.inftool.core.model.Difficult.ULT
import cn.anling.inftool.core.model.ProcessedDiveRecord
import cn.anling.inftool.core.ranking.ClearType
import cn.anling.inftool.core.ranking.Difficult
import cn.anling.inftool.core.ranking.JudgementContainer
import cn.anling.inftool.core.ranking.PlayRecord
import cn.anling.inftool.core.ranking.PlayRecordsContainer
import cn.anling.inftool.lib.core.Result
import cn.anling.inftool.lib.core.ThrowableError
import cn.anling.inftool.lib.core.errorScopeSuspend
import cn.anling.inftool.lib.core.raise
import io.github.vinceglb.filekit.FileKit
import io.github.vinceglb.filekit.PlatformFile
import io.github.vinceglb.filekit.dialogs.openFileSaver
import io.github.vinceglb.filekit.writeString
import kotlinx.serialization.json.Json

object PlayExport {
    suspend fun export(
        username: String,
        highScores: List<ProcessedDiveRecord>,
    ): Result<PlatformFile?, ThrowableError> = errorScopeSuspend {
        FileKit.openFileSaver(
            suggestedName = "play",
            defaultExtension = ".json",
        )?.also { file ->
            file.writeString(
                Json.encodeToString(
                    PlayRecordsContainer(
                        userName = username,
                        records = highScores.map { (song, difficult, score, clearType, diveValue, judgement) ->
                            PlayRecord(
                                id = song.id,
                                difficult = when (difficult) {
                                    MIN -> Difficult.Minimal
                                    EVO -> Difficult.Evolved
                                    ULT -> Difficult.Ultimate
                                    FBD -> Difficult.Forbidden
                                },
                                score = score,
                                clearType = when (clearType) {
                                    PerfectDive -> ClearType.PerfectDive
                                    FullLink -> ClearType.FullLink
                                    DiveCleared -> ClearType.DiveCleared
                                    DiveFailed -> ClearType.DiveFailed
                                    None -> raise(ThrowableError(Exception("Unsupported clear type: None")))
                                },
                                diveValue = diveValue,
                                judgement = JudgementContainer(
                                    exactPlus = judgement.exactPlus,
                                    exactEarly = judgement.exactEarly,
                                    exactLate = judgement.exactLate,
                                    nearEarly = judgement.nearEarly,
                                    nearLate = judgement.nearLate,
                                    `break` = judgement.`break`,
                                )
                            )
                        },
                    )
                )
            )
        }
    }
}
