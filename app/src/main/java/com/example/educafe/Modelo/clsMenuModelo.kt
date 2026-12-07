package com.example.educafe.Modelo

class clsMenuModelo {

    suspend fun obtenerCategorias(): RespuestaApi<List<dataCategorias>> {
        return RetrofitClient.apiService.obtenerCategorias()
    }


    suspend fun obtenerProductos(
        idCategoria: Int
    ): RespuestaApi<List<dataProductos>> {
        return RetrofitClient.apiService.obtenerProductos(idCategoria)
    }

    suspend fun obtenerImagenesProducto(
        idProducto: Int
    ): RespuestaApi<List<dataImagenesProducto>> {
        return RetrofitClient.apiService.obtenerImagenesProducto(idProducto)
    }
}