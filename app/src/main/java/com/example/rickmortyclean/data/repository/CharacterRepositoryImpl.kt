package com.example.rickmortyclean.data.repository

import com.example.rickmortyclean.data.mapper.toDomain
import com.example.rickmortyclean.data.remote.CharacterRemoteDataSource
import com.example.rickmortyclean.domain.repository.CharacterRepository
import com.example.rickmortyclean.domain.result.AppError
import com.example.rickmortyclean.domain.result.AppResult
import retrofit2.HttpException
import java.io.IOException

class CharacterRepositoryImpl(private val remote: CharacterRemoteDataSource) : CharacterRepository {
    override suspend fun getCharacters(page: Int) = try {
        val response = remote.getCharacters(page)
        AppResult.Success(response.results.map { it.toDomain() })
    } catch (e: IOException) {
        AppResult.Error(AppError.NETWORK)
    } catch (e: HttpException) {
        AppResult.Error(if (e.code() >= 500) AppError.SERVER else AppError.UNKNOWN)
    } catch (e: Exception) {
        AppResult.Error(AppError.UNKNOWN)
    }

    override suspend fun getCharacter(id: Int) = try {
        AppResult.Success(remote.getCharacter(id).toDomain())
    } catch (e: IOException) {
        AppResult.Error(AppError.NETWORK)
    } catch (e: HttpException) {
        AppResult.Error(if (e.code() == 404) AppError.NOT_FOUND else if (e.code() >= 500) AppError.SERVER else AppError.UNKNOWN)
    } catch (e: Exception) {
        AppResult.Error(AppError.UNKNOWN)
    }
}