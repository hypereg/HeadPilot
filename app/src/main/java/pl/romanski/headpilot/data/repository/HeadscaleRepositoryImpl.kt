package pl.romanski.headpilot.data.repository

import pl.romanski.headpilot.data.remote.HeadscaleApi
import pl.romanski.headpilot.domain.repository.HeadscaleRepository
import javax.inject.Inject

class HeadscaleRepositoryImpl @Inject constructor(
    private val api: HeadscaleApi
) : HeadscaleRepository {

}