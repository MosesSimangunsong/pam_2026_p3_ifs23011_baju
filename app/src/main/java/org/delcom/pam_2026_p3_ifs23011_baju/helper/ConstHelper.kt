package org.delcom.pam_2026_p3_ifs23011_baju.helper

class ConstHelper {
    // Route Names
    enum class RouteNames(val path: String) {
        Home(path = "home"),
        Profile(path = "profile"),
        Baju(path = "baju"),                  // Menggantikan "plants"
        BajuDetail(path = "baju/{name}"),     // Menggantikan "plants/{name}"
    }
}