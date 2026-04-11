package com.sergioozzon.thousandsofcourses.ui.auth

import android.os.Bundle
import android.util.Patterns
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.core.widget.doOnTextChanged
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.lifecycle.lifecycleScope
import com.sergioozzon.thousandsofcourses.feature.auth.databinding.FragmentAuthBinding
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.launchIn
import kotlinx.coroutines.flow.onEach

class AuthFragment : Fragment() {

    interface AuthNavigator {
        fun onAuthSuccess()
    }

    companion object {
        fun newInstance() = AuthFragment()
    }

    private lateinit var binding: FragmentAuthBinding

    private val _isEmailValidState = MutableStateFlow(false)
    private val isEmailValidState = _isEmailValidState.asStateFlow()
    private val _isPasswordValidState = MutableStateFlow(false)
    private val isPasswordValidState = _isPasswordValidState.asStateFlow()

    private val viewModel: AuthViewModel by viewModels()

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?,
    ): View {
        binding = FragmentAuthBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        binding.apply {
            authButton.setOnClickListener {
                (activity as? AuthNavigator)?.onAuthSuccess()
            }
            emailInput.doOnTextChanged { text, _, _, _ ->
                _isEmailValidState.value = checkEmailValid(text?.toString())
            }
            passwordInput.doOnTextChanged { text, _, _, _ ->
                _isPasswordValidState.value = !text.isNullOrBlank()
            }

            vkButton.setOnClickListener {
                //TODO open browser
            }
            odnoklassnikiButton.setOnClickListener {
                //TODO open browser
            }
        }

        isEmailValidState
            .combine(isPasswordValidState) { isEmailValid, isPasswordValid ->
                isEmailValid && isPasswordValid
            }.onEach {
                binding.authButton.isEnabled = it
            }.launchIn(viewLifecycleOwner.lifecycleScope)


    }

    private fun checkEmailValid(email: String?): Boolean {
        return !email.isNullOrBlank() && Patterns.EMAIL_ADDRESS.matcher(email).matches()
    }
}
