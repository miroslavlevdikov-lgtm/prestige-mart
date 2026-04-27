package com.prestigemart.app.ui.composable.screen.onboarding

import androidx.annotation.DrawableRes
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.prestigemart.app.R
import com.prestigemart.app.ui.theme.DeepPurple
import com.prestigemart.app.ui.theme.LavenderBlue
import com.prestigemart.app.ui.viewmodel.PSTMOnboardingViewModel
import kotlinx.coroutines.launch
import org.koin.androidx.compose.koinViewModel

data class OnboardingContent(
    val title: String,
    val description: String,
    @field:DrawableRes val imageRes: Int
)

private val onboardingPagesContent = listOf<OnboardingContent>(
    OnboardingContent(
        title = "Premium Sport Gear",
        description = "Experience unparalleled performance with our professional-grade sports equipment designed for champions.",
        imageRes = R.drawable.onboarding_1,
    ),
    OnboardingContent(
        title = "Ultimate Durability",
        description = "Our apparel is crafted using high-tech materials ensuring maximum comfort and longevity in any conditions.",
        imageRes = R.drawable.onboarding_2,
    ),
    OnboardingContent(
        title = "Elite Store Service",
        description = "Join our community and benefit from expert advice, fast delivery, and premium support for your athletic journey.",
        imageRes = R.drawable.onboarding_3,
    ),
)

@Composable
fun OnboardingScreen(
    modifier: Modifier = Modifier,
    viewModel: PSTMOnboardingViewModel = koinViewModel(),
    onNavigateToHomeScreen: () -> Unit,
) {
    val onboardingSetState by viewModel.onboardingSetState.collectAsState()

    LaunchedEffect(onboardingSetState) {
        if (onboardingSetState) {
            onNavigateToHomeScreen()
        }
    }

    OnboardingScreenContent(
        modifier = modifier,
        onOnboardingComplete = viewModel::setOnboarded,
    )
}

@Composable
private fun OnboardingScreenContent(
    modifier: Modifier = Modifier,
    onOnboardingComplete: () -> Unit,
) {
    val pagerState = rememberPagerState(
        pageCount = { onboardingPagesContent.size }
    )
    val scope = rememberCoroutineScope()

    Column(modifier = modifier) {
        HorizontalPager(
            state = pagerState,
            modifier = Modifier
                .weight(1f)
                .fillMaxWidth(),
        ) { page ->
            OnboardingPage(
                onboardingContent = onboardingPagesContent[page]
            )
        }

        PagerIndicator(
            pageCount = pagerState.pageCount,
            currentPage = pagerState.currentPage,
            modifier = Modifier
                .align(Alignment.CenterHorizontally)
                .padding(vertical = 16.dp)
        )

        ControlPanel(
            isLastPage = pagerState.currentPage == pagerState.pageCount - 1,
            onNextClick = {
                if (pagerState.currentPage < pagerState.pageCount - 1) {
                    scope.launch {
                        pagerState.animateScrollToPage(
                            pagerState.currentPage + 1
                        )
                    }
                } else {
                    onOnboardingComplete()
                }
            },
            onSkipClick = onOnboardingComplete
        )
    }
}

@Composable
private fun PagerIndicator(
    pageCount: Int,
    currentPage: Int,
    modifier: Modifier = Modifier
) {
    Row(
        modifier = modifier,
        horizontalArrangement = Arrangement.spacedBy(8.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        repeat(pageCount) { iteration ->
            val isSelected = currentPage == iteration
            val color = if (isSelected) LavenderBlue else MaterialTheme.colorScheme.surfaceVariant
            val width = if (isSelected) 24.dp else 8.dp

            Box(
                modifier = Modifier
                    .height(8.dp)
                    .width(width)
                    .background(color = color, shape = CircleShape)
            )
        }
    }
}

@Composable
private fun ControlPanel(
    isLastPage: Boolean,
    onNextClick: () -> Unit,
    onSkipClick: () -> Unit,
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(top = 10.dp, bottom = 30.dp)
            .padding(horizontal = 15.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically,
    ) {
        val buttonShape = RoundedCornerShape(12.dp)
        TextButton(
            onClick = onSkipClick,
        ) {
            Text(
                text = stringResource(R.string.skip_button_title),
                style = MaterialTheme.typography.labelLarge.copy(
                    fontSize = 20.sp,
                    color = LavenderBlue
                ),
            )
        }

        Button(
            onClick = onNextClick,
            modifier = Modifier
                .height(56.dp)
                .background(
                    brush = androidx.compose.ui.graphics.Brush.linearGradient(
                        colors = listOf(LavenderBlue, DeepPurple)
                    ),
                    shape = buttonShape
                ),
            shape = buttonShape,
            colors = androidx.compose.material3.ButtonDefaults.buttonColors(
                containerColor = androidx.compose.ui.graphics.Color.Transparent,
                contentColor = androidx.compose.ui.graphics.Color.White
            ),
            contentPadding = androidx.compose.foundation.layout.PaddingValues(horizontal = 24.dp)
        ) {
            Text(
                text = if (isLastPage)
                    stringResource(R.string.start_button_title)
                else
                    stringResource(R.string.next_button_title),
                style = MaterialTheme.typography.labelLarge.copy(fontSize = 20.sp),
            )
        }
    }
}