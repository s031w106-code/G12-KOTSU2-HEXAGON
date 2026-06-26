import requests


def getTrafficInfo():

    # 本来はJRなどのAPI URL
    url = "https://example.com/train"

    response = requests.get(url)

    data = response.json()


    trafficID = data["trafficID"]
    companyName = data["companyName"]
    delayStatus = data["delayStatus"]
    suspensionStatus = data["suspensionStatus"]


    return {
        "trafficID": trafficID,
        "companyName": companyName,
        "delayStatus": delayStatus,
        "suspensionStatus": suspensionStatus
    }