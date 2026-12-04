package com.example.osnovi.domain.mapper

import com.example.osnovi.data.model.User
import com.example.osnovi.presentation.model.UserUI


fun mapUser(user : User) : UserUI {
        return UserUI(
            id = user.id,
            fullName = "${user.name} ${user.username}",
            email = user.email,
            address = user.address
 )

}
