package com.example.gestureapp

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.view.GestureDetector
import android.view.MotionEvent
import android.widget.TextView

class MainActivity : AppCompatActivity(),
    GestureDetector.OnGestureListener,
    GestureDetector.OnDoubleTapListener {

    private lateinit var gestureDetector: GestureDetector
    private lateinit var gestureText: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        gestureText = findViewById(R.id.gestureText)

        gestureDetector = GestureDetector(this, this)
        gestureDetector.setOnDoubleTapListener(this)
    }

    override fun onTouchEvent(event: MotionEvent): Boolean {
        gestureDetector.onTouchEvent(event)
        return super.onTouchEvent(event)
    }

    override fun onDown(e: MotionEvent): Boolean {
        gestureText.text = "Down Gesture"
        return true
    }

    override fun onShowPress(e: MotionEvent) {
        gestureText.text = "Show Press"
    }

    override fun onSingleTapUp(e: MotionEvent): Boolean {
        gestureText.text = "Single Tap"
        return true
    }

    override fun onScroll(
        e1: MotionEvent,
        e2: MotionEvent,
        distanceX: Float,
        distanceY: Float
    ): Boolean {
        gestureText.text = "Scrolling"
        return true
    }

    override fun onLongPress(e: MotionEvent) {
        gestureText.text = "Long Press"
    }

    override fun onFling(
        e1: MotionEvent,
        e2: MotionEvent,
        velocityX: Float,
        velocityY: Float
    ): Boolean {
        gestureText.text = "Fling Gesture"
        return true
    }

    override fun onSingleTapConfirmed(e: MotionEvent): Boolean {
        gestureText.text = "Single Tap Confirmed"
        return true
    }

    override fun onDoubleTap(e: MotionEvent): Boolean {
        gestureText.text = "Double Tap"
        return true
    }

    override fun onDoubleTapEvent(e: MotionEvent): Boolean {
        return true
    }
}