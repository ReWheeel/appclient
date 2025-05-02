package org.app.rewheel.serviceImpl

import org.app.rewheel.models.Business
import org.app.rewheel.service.BusinessService

class BusinessServiceImpl : BusinessService {
    override suspend fun allBusinesses(): List<Business> {
        TODO("Not yet implemented")
    }

    override suspend fun createBusiness(business: Business): Boolean {
        TODO("Not yet implemented")
    }

    override suspend fun getBusinessByUUID(uuid: String): Business {
        TODO("Not yet implemented")
    }

    override suspend fun updateBusiness(business: Business): Boolean {
        TODO("Not yet implemented")
    }

    override suspend fun updateBusinessStatus(
        business: Business,
        boolean: Boolean
    ): Boolean {
        TODO("Not yet implemented")
    }

    override suspend fun deleteBusiness(uuid: String): Boolean {
        TODO("Not yet implemented")
    }
}