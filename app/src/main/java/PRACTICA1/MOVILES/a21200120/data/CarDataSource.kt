package PRACTICA1.MOVILES.a21200120.data

// CarDataSource.kt
fun getMockCars(): List<Car> {
    return listOf(
        Car("Ferrari", "SF90 Stradale", 507300.00, "https://cdn.ferrari.com/cms/network/media/img/resize/5ddb974a2cd936528b78a87b?width=768"),
        Car("Lamborghini", "Huracán EVO", 261274.00, "https://www.lamborghini.com/sites/it-en/files/DAM/lamborghini/facelift_2019/homepage/families-gallery/mobile/huracan_evo_mobile.jpg"),
        Car("Porsche", "911 GT3 RS", 241300.00, "https://files.porsche.com/filestore/image/multimedia/none/992-gt3-rs-modelimage-sideshot/model/cfbb8ed3-1a15-11ed-80f5-005056bbdc38/porsche-model.png"),
        Car("McLaren", "720S", 299000.00, "https://media.mclaren.com/media/images/mclaren-720s--1-2048x1254.jpg")
        // Add more cars if you like
    )
}
