package com.sergioozzon.thousandsofcourses.ui.auth

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.core.widget.doOnTextChanged
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.lifecycle.lifecycleScope
import com.sergioozzon.thousandsofcourses.feature.auth.databinding.FragmentAuthBinding
import com.sergioozzon.thousandsofcourses.utils.constants.OK_URL
import com.sergioozzon.thousandsofcourses.utils.constants.VK_URL
import com.sergioozzon.thousandsofcourses.utils.openInWeb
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
                viewModel.checkEmail(text.toString())
            }
            passwordInput.doOnTextChanged { text, _, _, _ ->
                viewModel.checkPassword(text.toString())
            }

            vkButton.setOnClickListener {
                openInWeb(requireContext(), VK_URL)
            }
            odnoklassnikiButton.setOnClickListener {
                openInWeb(requireContext(), OK_URL)
            }
        }

        viewModel.isCredsValid
            .onEach { binding.authButton.isEnabled = it }
            .launchIn(viewLifecycleOwner.lifecycleScope)


    }
}
