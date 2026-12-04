package com.mortimort.zork.engine

internal class NoSuchKeyException : Exception {
    constructor() : super()
    constructor(s: String) : super(s)
}
