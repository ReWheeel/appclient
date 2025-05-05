package org.app.rewheel.service

import org.app.rewheel.models.Business

interface BusinessService {
    suspend fun allBusinesses(): List<Business>
    suspend fun createBusiness(business: Business): Business
    suspend fun getBusinessByUUID(uuid: String): Business
    suspend fun updateBusiness(business: Business): Business
    suspend fun updateBusinessStatus(business: Business, status: Boolean): Boolean
    suspend fun deleteBusiness(business: Business): Boolean
}