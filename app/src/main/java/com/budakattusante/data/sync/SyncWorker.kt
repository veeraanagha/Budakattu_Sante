package com.budakattusante.data.sync

import android.content.Context
import androidx.hilt.work.HiltWorker
import androidx.work.*
import com.budakattusante.domain.usecase.SyncOfflineDataUseCase
import dagger.assisted.Assisted
import dagger.assisted.AssistedInject
import java.util.concurrent.TimeUnit

@HiltWorker
class SyncWorker @AssistedInject constructor(
    @Assisted context: Context,
    @Assisted params: WorkerParameters,
    private val syncOfflineDataUseCase: SyncOfflineDataUseCase
) : CoroutineWorker(context, params) {

    override suspend fun doWork(): Result {
        return when (val result = syncOfflineDataUseCase()) {
            is com.budakattusante.domain.usecase.SyncResult.Success -> Result.success()
            is com.budakattusante.domain.usecase.SyncResult.Error -> Result.retry()
        }
    }

    companion object {
        private const val SYNC_WORK_NAME = "budakattu_sante_sync"

        fun schedule(context: Context) {
            val constraints = Constraints.Builder()
                .setRequiredNetworkType(NetworkType.CONNECTED)
                .build()

            val syncRequest = PeriodicWorkRequestBuilder<SyncWorker>(
                15, TimeUnit.MINUTES
            )
                .setConstraints(constraints)
                .setBackoffCriteria(
                    BackoffPolicy.EXPONENTIAL,
                    WorkRequest.MIN_BACKOFF_MILLIS,
                    TimeUnit.MILLISECONDS
                )
                .build()

            WorkManager.getInstance(context).enqueueUniquePeriodicWork(
                SYNC_WORK_NAME,
                ExistingPeriodicWorkPolicy.KEEP,
                syncRequest
            )
        }

        fun triggerImmediateSync(context: Context) {
            val constraints = Constraints.Builder()
                .setRequiredNetworkType(NetworkType.CONNECTED)
                .build()

            val syncRequest = OneTimeWorkRequestBuilder<SyncWorker>()
                .setConstraints(constraints)
                .build()

            WorkManager.getInstance(context).enqueue(syncRequest)
        }
    }
}
