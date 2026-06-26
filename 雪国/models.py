class TrafficInfo(db.Model):

    trafficID = db.Column(
        db.Integer,
        primary_key=True
    )

    regionID = db.Column(
        db.Integer
    )

    companyName = db.Column(
        db.String(50)
    )

    delayStatus = db.Column(
        db.String(50)
    )

    suspensionStatus = db.Column(
        db.String(50)
    )