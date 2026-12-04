// Validar código de estado HTTP 200
def statusCode = messageExchange.response.responseHeaders["#status#"][0]
assert statusCode.contains("200") : "Se esperaba HTTP 200 pero se recibió: ${statusCode}"

// Validar tiempo de respuesta menor a 2000 ms
def responseTime = messageExchange.timeTaken
assert responseTime < 2000 : "Tiempo de respuesta excedido: ${responseTime} ms"

log.info("Validación exitosa en ${responseTime} ms")
