package com.example.ics.Screens.splash;

import androidx.lifecycle.ViewModelProvider;

import android.os.Bundle;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import com.example.ics.R;
import com.example.ics.Screens.landing.LandingFragment;
import com.example.ics.core.BaseFragment;

public class SplashFragment extends BaseFragment<SplashViewModel> {

    public static SplashFragment newInstance() {
        return new SplashFragment();
    }

    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_splash, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        viewModel = getViewModel(SplashViewModel.class);

        this.navigationHost.navigateTo(LandingFragment.newInstance(), false);
    }

    /**
     * Returns the title of the fragment.
     *
     * @return the title string for the Landing screen.
     */
    @NonNull
    @Override
    protected String getTitle() {
        return "";
    }

    /**
     * Indicates whether the back button should be shown in the action bar.
     *
     * @return true to show the back button, false otherwise.
     */
    @Override
    protected boolean shouldShowBackButton() {
        return false;
    }

}