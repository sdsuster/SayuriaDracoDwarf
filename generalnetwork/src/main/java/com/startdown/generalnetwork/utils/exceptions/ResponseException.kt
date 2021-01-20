package com.startdown.generalnetwork.utils.exceptions

class ResponseException(code: Int?, status: String?, errors: MutableMap<String, MutableList<String>>?): Exception(errorsToMessage(errors))
//    "Terjadi kesalahan $code, Status: $status"
{
    companion object{
        fun errorsToMessage(errors: MutableMap<String, MutableList<String>>?):String{

            var s = "";
            errors?.forEach { entry ->
                entry.value.forEach {
                    s+="$it. " }
            }
            if(errors == null){
                s+="Unexpected Error!"
            }
            return s;
        }
    }
}