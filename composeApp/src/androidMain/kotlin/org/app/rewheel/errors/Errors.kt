package org.app.rewheel.errors
import org.app.rewheel.errors.GlobalException

//! 4xx - Errors for the client
class BadRequestException(
    message: String = "Bad request"
) : GlobalException(400, message)

class UnauthorizedException(
    message: String = "Unauthorized"
) : GlobalException(401, message)

class AuthenticationException(
    message: String = "Invalid authentication"
) : GlobalException(401, message)

class ForbiddenException(
    message: String = "Forbidden"
) : GlobalException(403, message)

class ResourceNotFoundException(
    message: String = "Resource not found"
) : GlobalException(404, message)

class TimeoutException(
    message: String = "Request timeout"
) : GlobalException(408, message)

class ConflictException(
    message: String = "Conflict"
) : GlobalException(409, message)

class ValidationException(
    message: String = "Validation failed"
) : GlobalException(422, message)


//! 5xx - Errors for the server
class InternalServerException(
    message: String = "Internal server error"
) : GlobalException(500, message)

class ServerErrorException(
    message: String = "Server error"
) : GlobalException(500, message)

class ServiceUnavailableException(
    message: String = "Service unavailable"
) : GlobalException(503, message)

class NetworkException(
    message: String = "Network error"
) : GlobalException(503, message)

class UnknownApiException(
    message: String = "Unknown API error"
) : GlobalException(520, message)
