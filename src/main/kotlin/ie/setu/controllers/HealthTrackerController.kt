package ie.setu.controllers

import ie.setu.domain.repository.UserDAO
import com.fasterxml.jackson.module.kotlin.jacksonObjectMapper
import com.fasterxml.jackson.module.kotlin.readValue
import io.javalin.http.Context
import ie.setu.domain.User

object HealthTrackerController {

    private val userDao = UserDAO()

    fun getAllUsers(ctx: Context) {
        ctx.json(userDao.getAll())
    }

    fun getUserByUserId(ctx: Context) {
        val user = userDao.findById(ctx.pathParam("user-id").toInt())
        if (user != null) {
            ctx.json(user)
        } else {
            ctx.status(404)
        }
    }

    fun addUser(ctx: Context) {
        val mapper = jacksonObjectMapper()
        val user = mapper.readValue<User>(ctx.body())
        userDao.save(user)
        ctx.status(201)
        ctx.json(user)
    }

    fun getUserByEmail(ctx: Context) {
        val user = userDao.findByEmail(ctx.pathParam("email"))
        if (user != null) ctx.json(user) else ctx.status(404)
    }

    fun deleteUser(ctx: Context) {
        val id = ctx.pathParam("user-id").toInt()
        if (userDao.findById(id) == null) {
            ctx.status(404)
            return
        }
        userDao.delete(id)
        ctx.status(204)
    }

    fun updateUser(ctx: Context) {
        val id = ctx.pathParam("user-id").toInt()
        if (userDao.findById(id) == null) {
            ctx.status(404)
            return
        }
        val user = jacksonObjectMapper().readValue<User>(ctx.body())
        userDao.update(id, user)
        ctx.status(204)
    }

}