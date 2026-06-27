# EnviarLecturas.py  (BASE - INCOMPLETO)
# Envia lecturas de estaciones a una cola de ActiveMQ por STOMP.
# El alumno debe COMPLETAR la generacion de los datos con Faker (TODO Pregunta 3).
from faker import Faker
import stomp
import random
fake = Faker()
sep = "|"
conn = stomp.Connection([('localhost', 61613)])
conn.connect('guest', 'guest', wait=True)

vistas = set()
enviadas = 0
while enviadas < 10:
    estacion = "EST-" + str(fake.unique.random_int(min=1, max=9999))
    estacion = "EST-" + str(fake.unique.random_int(min=1, max=9999))
    ciudad = fake.city()
    temp = f"{round(random.uniform(-5, 38), 1)} C"
    cadena = estacion + sep + ciudad + sep + temp
    if cadena in vistas:
       continue
    vistas.add(cadena)
    conn.send('/queue/Estaciones', cadena)
    print(enviadas, cadena)
    enviadas += 1

    # TODO (Pregunta 3): generar con Faker datos DISTINTOS para cada lectura:
    #   ciudad   = fake.city()
    #   temp     = ... (ej. un numero aleatorio + " C")
    #   y armar la cadena:  estacion|ciudad|temp


conn.disconnect()
