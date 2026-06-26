from api.train_api import getTrafficInfo


@app.route("/traffic")
def traffic():

    info = getTrafficInfo()

    return info