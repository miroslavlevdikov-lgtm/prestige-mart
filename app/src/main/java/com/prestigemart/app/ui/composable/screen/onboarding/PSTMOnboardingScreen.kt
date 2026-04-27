package com.prestigemart.app.ui.composable.screen.onboarding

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
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.FilledTonalButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.prestigemart.app.R
import com.prestigemart.app.ui.viewmodel.PSTMOnboardingViewModel
import kotlinx.coroutines.launch
import org.koin.androidx.compose.koinViewModel

data class OnboardingContent(
    val title: String,
    val description: String,
    val imageUrl: String
)

private val onboardingPagesContent = listOf(
    OnboardingContent(
        title = "Curated Elite Gear",
        description = "Every product in PrestigeMart is handpicked by seasoned athletes and gear experts — no compromise on performance.",
        imageUrl = "https://images.unsplash.com/photo-1571008887538-b36bb32f4571?w=800",
    ),
    OnboardingContent(
        title = "Your Training, Elevated",
        description = "From studio yoga to alpine expeditions, discover equipment engineered for your specific discipline and intensity level.",
        imageUrl = "https://images.unsplash.com/photo-1534438327276-14e5300c3a48?w=800",
    ),
    OnboardingContent(
        title = "Gear Built to Endure",
        description = "We source from brands that stand behind their craft with rigorous field-testing, so your kit outlasts your most ambitious goals.",
        imageUrl = "https://images.unsplash.com/photo-1622260614153-03223fb72052?w=800",
    ),
    OnboardingContent(
        title = "Fast, Seamless Checkout",
        description = "Secure payments and rapid delivery mean your new kit arrives before your next training block begins.",
        imageUrl = "https://images.unsplash.com/photo-1523275335684-37898b6baf30?w=800",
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
    val pagerState = rememberPagerState(pageCount = { onboardingPagesContent.size })
    val scope = rememberCoroutineScope()

    Column(modifier = modifier) {
        HorizontalPager(
            state = pagerState,
            modifier = Modifier
                .weight(1f)
                .fillMaxWidth(),
        ) { page ->
            OnboardingPage(onboardingContent = onboardingPagesContent[page])
        }

        PagerIndicator(
            pageCount = pagerState.pageCount,
            currentPage = pagerState.currentPage,
            modifier = Modifier
                .align(Alignment.CenterHorizontally)
                .padding(vertical = 20.dp)
        )

        ControlPanel(
            isLastPage = pagerState.currentPage == pagerState.pageCount - 1,
            onNextClick = {
                if (pagerState.currentPage < pagerState.pageCount - 1) {
                    scope.launch { pagerState.animateScrollToPage(pagerState.currentPage + 1) }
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
        horizontalArrangement = Arrangement.spacedBy(6.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        repeat(pageCount) { iteration ->
            val isSelected = currentPage == iteration
            val width = if (isSelected) 28.dp else 8.dp
            val height = 8.dp
            val color = if (isSelected)
                MaterialTheme.colorScheme.primary
            else
                MaterialTheme.colorScheme.primary.copy(alpha = 0.25f)

            Box(
                modifier = Modifier
                    .height(height)
                    .width(width)
                    .background(color = color, shape = RoundedCornerShape(4.dp))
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
    val buttonShape = RoundedCornerShape(50)
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(bottom = 36.dp)
            .padding(horizontal = 20.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically,
    ) {
        FilledTonalButton(
            onClick = onSkipClick,
            shape = buttonShape,
        ) {
            Text(
                text = stringResource(R.string.skip_button_title),
                style = MaterialTheme.typography.labelLarge.copy(
                    fontSize = 16.sp,
                    fontWeight = FontWeight.SemiBold
                ),
            )
        }

        Button(
            onClick = onNextClick,
            modifier = Modifier.height(48.dp),
            shape = buttonShape,
            colors = ButtonDefaults.buttonColors(
                containerColor = MaterialTheme.colorScheme.primary,
                contentColor = MaterialTheme.colorScheme.onPrimary,
            ),
        ) {
            Text(
                text = if (isLastPage)
                    stringResource(R.string.start_button_title)
                else
                    stringResource(R.string.next_button_title),
                style = MaterialTheme.typography.labelLarge.copy(
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Bold,
                ),
            )
        }
    }
}
