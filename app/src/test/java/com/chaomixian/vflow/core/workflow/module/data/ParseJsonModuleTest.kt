package com.chaomixian.vflow.core.workflow.module.data

import com.chaomixian.vflow.core.types.basic.VDictionary
import com.chaomixian.vflow.core.types.basic.VList
import com.chaomixian.vflow.core.types.basic.VNull
import org.json.JSONArray
import org.json.JSONObject
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class ParseJsonModuleTest {

    @Test
    fun jsonValueToVObject_preservesNestedJsonTypes() {
        val source = FakeJsonObject(
            linkedMapOf(
                "name" to "Ada",
                "roles" to FakeJsonArray(listOf("admin", JSONObject.NULL))
            )
        )

        val converted = jsonValueToVObject(source)

        assertTrue(converted is VDictionary)
        val user = converted as VDictionary
        assertEquals("Ada", user.raw["name"]?.asString())
        val roles = user.raw["roles"]
        assertTrue(roles is VList)
        assertEquals("admin", (roles as VList).raw.first().asString())
        assertTrue(roles.raw[1] is VNull)
    }

    @Test
    fun jsonValueToVObject_preservesJsonNull() {
        assertTrue(jsonValueToVObject(JSONObject.NULL) is VNull)
    }

    private class FakeJsonObject(
        private val values: LinkedHashMap<String, Any>
    ) : JSONObject() {
        override fun keys(): MutableIterator<String> = values.keys.iterator()
        override fun get(name: String): Any = values.getValue(name)
    }

    private class FakeJsonArray(
        private val values: List<Any>
    ) : JSONArray() {
        override fun length(): Int = values.size
        override fun get(index: Int): Any = values[index]
    }
}
