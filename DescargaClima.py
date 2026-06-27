# DescargaClima.py  (COMPLETO)
# Consulta una API publica externa de clima (open-meteo) y muestra la
# temperatura actual para una ciudad. Es un sistema externo (ver rutas.txt).
import requests

def temperatura_actual(lat, lon):
    url = "https://api.open-meteo.com/v1/forecast"
    params = {"latitude": lat, "longitude": lon, "current_weather": True}
    r = requests.get(url, params=params, timeout=10)
    r.raise_for_status()
    data = r.json()
    return data.get("current_weather", {})

if __name__ == "__main__":
    # Lima, Peru
    actual = temperatura_actual(-12.0464, -77.0428)
    print("Clima actual (Lima):", actual)
