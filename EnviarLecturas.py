# EnviarLecturas.py  (BASE - INCOMPLETO)
# Envia lecturas de estaciones a una cola de ActiveMQ por STOMP.
# El alumno debe COMPLETAR la generacion de los datos con Faker (TODO Pregunta 3).
from faker import Faker
import stomp

fake = Faker()
sep = "|"
conn = stomp.Connection([('localhost', 61613)])
conn.connect('guest', 'guest', wait=True)

for x in range(10):
    estacion = "EST-" + str(fake.unique.random_int(min=1, max=9999))
    # TODO (Pregunta 3): generar con Faker datos DISTINTOS para cada lectura:
    #   ciudad   = fake.city()
    #   temp     = ... (ej. un numero aleatorio + " C")
    #   y armar la cadena:  estacion|ciudad|temp
    cadena = estacion + sep + "TODO_ciudad" + sep + "TODO_temp"
    conn.send('/queue/Estaciones', cadena)
    print(x, cadena)

conn.disconnect()
