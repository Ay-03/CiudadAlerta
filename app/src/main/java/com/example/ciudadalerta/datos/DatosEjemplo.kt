package com.example.ciudadalerta.datos

import com.example.ciudadalerta.modelos.Categoria
import com.example.ciudadalerta.modelos.Estado
import com.example.ciudadalerta.modelos.Incidencia

val datosEjemplo = listOf(
    Incidencia(
        1, "Baches en la Calle Av. Madrid", Categoria.BACHES,
        "Bache profundo junto al paso de peatones. Supone un riesgo para bicicletas y " +
                "vehiculos, especialmente por la noche.",
        "Hoy, 09:42", Estado.EN_CURSO, "Avenida de Madrid, 25","https://images.pexels.com/photos/31172239/pexels-photo-31172239.jpeg"
    ),
    Incidencia(
        2, "Farola sin luz en el parque", Categoria.ALUMBRADO,
        "La farola de la entrada del parque no se enciende por la noche. El camino queda " +
                "completamente a oscuras y da bastante inseguridad.",
        "Hoy, 08:15", Estado.PENDIENTE, "Parque de la Constitucion, entrada norte","https://images.pexels.com/photos/27732612/pexels-photo-27732612.jpeg"
    ),
    Incidencia(
        3, "Contenedores desbordados", Categoria.BASURA,
        "Los contenedores de la esquina estan llenos desde el fin de semana y hay bolsas " +
                "tiradas por la acera. Empieza a oler mal.",
        "Ayer, 20:30", Estado.RESUELTA, "Avenida de Andalucia, 52","https://images.pexels.com/photos/24181603/pexels-photo-24181603.jpeg"
    ),
    Incidencia(
        4, "Banco roto en la plaza", Categoria.MOBILIARIO,
        "El banco de madera junto a la fuente tiene dos tablones partidos y es peligroso " +
                "sentarse en el.",
        "Ayer, 17:05", Estado.PENDIENTE, "Plaza del Ayuntamiento","https://images.pexels.com/photos/27757606/pexels-photo-27757606.jpeg"
    ),
    Incidencia(
        5, "Bache profundo en la rotonda", Categoria.BACHES,
        "Al salir de la rotonda hay un hoyo muy profundo que no se ve bien cuando llueve. " +
                "Las motos son las que mas riesgo corren.",
        "Hace 2 dias, 13:20", Estado.EN_CURSO, "Rotonda de la Estacion","https://images.pexels.com/photos/31573260/pexels-photo-31573260.jpeg"
    ),
    Incidencia(
        6, "Papelera caida en la avenida", Categoria.MOBILIARIO,
        "La papelera esta tirada en el suelo desde hace dias y la basura se esparce con el viento.",
        "Hace 3 dias, 11:10", Estado.RESUELTA, "Avenida de la Libertad, 3","https://images.pexels.com/photos/28238393/pexels-photo-28238393.jpeg"
    )
)