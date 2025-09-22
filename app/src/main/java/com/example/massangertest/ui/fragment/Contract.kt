package com.example.massangertest.ui.fragment

import android.os.Bundle
import android.util.Log
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ProgressBar
import androidx.fragment.app.Fragment
import androidx.lifecycle.Observer
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.massangertest.R
import com.example.massangertest.data.repository.ChatRepository
import com.example.massangertest.utils.adapter.ContactsAdapter
import com.example.massangertest.utils.cookies.CookieManager
import com.example.massangertest.viewmodel.ChatViewModel


class Contract : Fragment() {




    private lateinit var recyclerView: RecyclerView
    private lateinit var adapter: ContactsAdapter
    private lateinit var progressBar: ProgressBar
    private lateinit var viewModelChat: ChatViewModel
    private var jwtToken: String = ""

//    private lateinit var recyclerView: RecyclerView
//    private lateinit var adapter: ContactsAdapter
//    private lateinit var progressBar: ProgressBar
//    private var jwtToken: String = ""
//
//
//
//    // ✅ Correct ViewModel initialization
//    private val viewModelChat: ChatViewModel by viewModels {
//        val repo = ChatRepository(requireContext())
//        object : androidx.lifecycle.ViewModelProvider.Factory {
//            override fun <T : androidx.lifecycle.ViewModel> create(modelClass: Class<T>): T {
//                return ChatViewModel(repo) as T
//            }
//        }
//    }



    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        // Inflate the layout for this fragment
        var view = inflater.inflate(R.layout.fragment_contract, container, false)



        recyclerView = view.findViewById(R.id.recyclerAllUsers)
        progressBar = view.findViewById(R.id.progressBar)
        adapter = ContactsAdapter(emptyList())
        recyclerView.layoutManager = LinearLayoutManager(requireContext())
        recyclerView.adapter = adapter

        return view
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        // ✅ Initialize ViewModel AFTER fragment is attached
        val repo = ChatRepository(requireContext())
        viewModelChat = ViewModelProvider(this, object : ViewModelProvider.Factory {
            override fun <T : ViewModel> create(modelClass: Class<T>): T {
                return ChatViewModel(repo) as T
            }
        })[ChatViewModel::class.java]

        // Get JWT token safely
        jwtToken = CookieManager.getCookies(requireContext()).toString()
        Log.d("ContractFragment", "JWT Token: $jwtToken")

        if (jwtToken.isNotEmpty()) {
            viewModelChat.fetchContacts(jwtToken)
        } else {
            Log.e("ContractFragment", "❌ No JWT token found")
        }

        // Observe contacts
        viewModelChat.contacts.observe(viewLifecycleOwner, Observer { contacts ->
            if (contacts != null) {
                adapter.updateData(contacts)
            }
        })

        // Observe loading state
        viewModelChat.isLoading.observe(viewLifecycleOwner, Observer { isLoading ->
            progressBar.visibility = if (isLoading) View.VISIBLE else View.GONE
        })

        // Observe errors
        viewModelChat.error.observe(viewLifecycleOwner, Observer { error ->
            error?.let {
                Log.e("ContractFragment", "Error fetching contacts: $it")
            }
        })
    }
}

//
//        recyclerView = view.findViewById(R.id.recyclerAllUsers)
//        progressBar = view.findViewById(R.id.progressBar)
//        adapter = ContactsAdapter(emptyList())
//
//        recyclerView.layoutManager = LinearLayoutManager(requireContext())
//        recyclerView.adapter = adapter
//
//        // Get JWT token
//        jwtToken = CookieManager.getCookies(requireContext()).toString()
//        Log.d("ContractFragment", "JWT Token: $jwtToken")
//
//
//        recyclerView.visibility = View.GONE
//        progressBar.visibility= View.VISIBLE
//
//
//        if (jwtToken.isNotEmpty()) {
//            viewModelChat.fetchContacts(jwtToken)
//        } else {
//            Log.e("ContractFragment", "❌ No JWT token found")
//        }
//
//        // Observe contacts
//        viewModelChat.contacts.observe(viewLifecycleOwner, Observer { contacts ->
//            if (!contacts.isNullOrEmpty()) {
//                Log.d("ContractFragment", "✅ Contacts list: $contacts")
//                adapter.updateData(contacts)
//                recyclerView.visibility = View.VISIBLE
//                progressBar.visibility = View.GONE
//            } else {
//                Log.e("ContractFragment", "❌ No contacts found")
//
//            }
//        })
//
//
//
//
//
//
//
//
//
//
//
//
//
//        return view
//    }
//
//}