package com.prestigemart.app.ui.composable.screen.onboarding

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.constraintlayout.compose.ConstraintLayout


@Composable
fun OnboardingPage(onboardingContent: OnboardingContent) {
    ConstraintLayout(modifier = Modifier.fillMaxSize()) {
        val (imageRef, titleRef, descRef) = createRefs()

        Image(
            painter = painterResource(id = onboardingContent.imageRes),
            contentDescription = null,
            contentScale = ContentScale.Crop,
            modifier = Modifier
                .size(300.dp)
                .clip(RoundedCornerShape(topStart = 80.dp, bottomEnd = 80.dp))
                .constrainAs(imageRef) {
                    top.linkTo(parent.top, margin = 60.dp)
                    start.linkTo(parent.start)
                    end.linkTo(parent.end)
                }
        )

        Text(
            text = onboardingContent.title,
            style = MaterialTheme.typography.headlineSmall.copy(
                textAlign = TextAlign.Center
            ),
            modifier = Modifier
                .constrainAs(titleRef) {
                    top.linkTo(imageRef.bottom, margin = 40.dp)
                    start.linkTo(parent.start)
                    end.linkTo(parent.end)
                }
                .padding(horizontal = 32.dp)
        )

        Text(
            text = onboardingContent.description,
            style = MaterialTheme.typography.bodyLarge.copy(
                textAlign = TextAlign.Center,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            ),
            modifier = Modifier
                .constrainAs(descRef) {
                    top.linkTo(titleRef.bottom, margin = 16.dp)
                    start.linkTo(parent.start)
                    end.linkTo(parent.end)
                }
                .padding(horizontal = 32.dp)
        )
    }
}