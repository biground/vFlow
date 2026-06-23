package com.chaomixian.vflow.core.workflow.module.triggers

import android.os.Parcel
import android.os.Parcelable

data class PressureChangeTriggerData(
    val direction: String,
    val pressure: Float,
    val pressureDelta: Float,
) : Parcelable {
    constructor(parcel: Parcel) : this(
        direction = parcel.readString().orEmpty(),
        pressure = parcel.readFloat(),
        pressureDelta = parcel.readFloat(),
    )

    override fun writeToParcel(parcel: Parcel, flags: Int) {
        parcel.writeString(direction)
        parcel.writeFloat(pressure)
        parcel.writeFloat(pressureDelta)
    }

    override fun describeContents(): Int = 0

    companion object CREATOR : Parcelable.Creator<PressureChangeTriggerData> {
        override fun createFromParcel(parcel: Parcel): PressureChangeTriggerData {
            return PressureChangeTriggerData(parcel)
        }

        override fun newArray(size: Int): Array<PressureChangeTriggerData?> {
            return arrayOfNulls(size)
        }
    }
}
