package com.startdown.sayuria.utils.exceptions

class ResponseException(code: Int?, status: String?, errors: MutableMap<String, MutableList<String>>?):
    Exception("Terjadi kesalahan $code, Status: $status") {
}