package com.example.imilipocket.ui.onboarding

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.imilipocket.R
import com.example.imilipocket.databinding.ItemOnboardingBinding

class OnboardingViewPagerAdapter : RecyclerView.Adapter<OnboardingViewPagerAdapter.OnboardingViewHolder>() {

    private val onboardingItems = listOf(
        OnboardingItem(
            "Контролируйте каждый рубль",
            "С лёгкостью отслеживайте ежедневные расходы и доходы с помощью нашего интуитивного трекера",
            R.drawable.ic_onboarding_track
        ),
        OnboardingItem(
            "Ставьте цели и достигайте их",
            "Создавайте персональные бюджеты, устанавливайте цели по накоплениям и превращайте финансовые мечты в реальность",
            R.drawable.ic_onboarding_goals
        ),
        OnboardingItem(
            "Умные аналитические данные",
            "Получайте персонализированные финансовые советы и аналитику, чтобы принимать более разумные решения о деньгах",
            R.drawable.ic_onboarding_insights
        )
    )

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): OnboardingViewHolder {
        val binding = ItemOnboardingBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
        return OnboardingViewHolder(binding)
    }

    override fun onBindViewHolder(holder: OnboardingViewHolder, position: Int) {
        holder.bind(onboardingItems[position])
    }

    override fun getItemCount() = onboardingItems.size

    class OnboardingViewHolder(private val binding: ItemOnboardingBinding) :
        RecyclerView.ViewHolder(binding.root) {

        fun bind(item: OnboardingItem) {
            binding.apply {
                textTitle.text = item.title
                textDescription.text = item.description
                imageOnboarding.setImageResource(item.imageResId)
            }
        }
    }

    data class OnboardingItem(
        val title: String,
        val description: String,
        val imageResId: Int
    )
} 