package org.app.rewheel.service

import org.app.rewheel.models.Business

interface BusinessService {
    suspend fun allBusinesses(): List<Business>
    suspend fun createBusiness(business: Business): Boolean
    suspend fun getBusinessByUUID(uuid: String): Business
    suspend fun updateBusiness(business: Business): Boolean
    suspend fun updateBusinessStatus(business: Business, boolean: Boolean): Boolean
    suspend fun deleteBusiness(uuid: String): Boolean
}