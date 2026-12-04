package com.example.ics.Screens.register;

import androidx.lifecycle.ViewModelProvider;

import android.os.Bundle;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import com.example.ics.R;
import com.example.ics.Screens.login.LoginViewModel;
import com.example.ics.core.BaseFragment;

public class RegisterFragment extends BaseFragment<RegisterViewModel> {


    public static RegisterFragment newInstance() {
        return new RegisterFragment();
    }

    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_register, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        viewModel = getViewModel(RegisterViewModel.class);
    }

    /**
     * Returns the title of the fragment.
     *
     * @return the title string for the Landing screen.
     */
    @NonNull
    @Override
    protected String getTitle() {
        return "Register";
    }
}