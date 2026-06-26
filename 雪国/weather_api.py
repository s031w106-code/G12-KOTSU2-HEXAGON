import requests


def getWeatherInfo():

    url = "https://www.jma.go.jp/bosai/forecast/data/forecast/030000.json"

    response = requests.get(url)

    data = response.json()


    areaName = data[0]["publishingOffice"]

    weather = data[0]["timeSeries"][0]["areas"][0]["weathers"][0]


    return {
        "地域": areaName,
        "天気": weather
    }


weather = getWeatherInfo()

print(weather)
