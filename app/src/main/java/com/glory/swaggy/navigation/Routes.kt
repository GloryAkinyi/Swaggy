package com.glory.swaggy.navigation

const val ROUT_HOME = "home"
const val ROUT_ABOUT = "about"
const val ROUT_DETAILS = "details"
const val ROUT_SPLASH = "splash"
const val ROUT_CONTACT = "contact"
const val ROUT_DASHBOARD2= "dashboard2"
const val ROUT_FORM= "form"

//Auth

const val ROUT_REGISTER= "register"
const val ROUT_LOGIN= "login"


//CRUD
//Product
const val ROUT_ADD_PRODUCT = "add_product"
const val ROUT_PRODUCT_LIST = "product_list"
const val ROUT_EDIT_PRODUCT = "edit_product/{productId}"

// ✅ Helper function for navigation
fun editProductRoute(productId: Int) = "edit_product/$productId"

