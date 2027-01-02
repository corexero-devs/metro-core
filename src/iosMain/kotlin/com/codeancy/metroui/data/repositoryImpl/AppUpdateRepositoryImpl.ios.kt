package com.codeancy.metroui.data.repositoryImpl

import com.codeancy.metroui.domain.models.AppUpdateUi
import com.codeancy.metroui.domain.repository.AppUpdateRepository

actual class AppUpdateRepositoryImpl : AppUpdateRepository {

    // App update prompt is disabled on iOS because APP_UPDATE_INFO uses Android versionCode.
    actual override suspend fun getAppUpdateInfo(): AppUpdateUi? = null

}