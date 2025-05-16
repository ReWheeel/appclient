package org.app.rewheel.usescase

import org.app.rewheel.models.Business
import org.app.rewheel.service.BusinessService

class BusinessUseCase(
    private val businessService: BusinessService
) {
    suspend fun getAll(): List<Business> {
        return businessService.allBusinesses()
    }

    suspend fun create(business: Business): Business {
        return businessService.createBusiness(business)
    }

    suspend fun getByUUID(uuid: String): Business {
        return businessService.getBusinessByUUID(uuid)
    }

    suspend fun update(business: Business): Business {
        return businessService.updateBusiness(business)
    }

    suspend fun updateStatus(business: Business, status: Boolean): Boolean {
        return businessService.updateBusinessStatus(business, status)
    }

    suspend fun delete(business: Business): Boolean {
        return businessService.deleteBusiness(business)
    }
}